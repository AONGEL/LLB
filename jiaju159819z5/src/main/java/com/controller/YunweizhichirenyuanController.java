package com.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import java.lang.*;
import java.math.*;
import com.utils.*;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletRequest;
import com.service.TokenService;
import com.entity.TokenEntity;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.annotation.IgnoreAuth;

import com.entity.YunweizhichirenyuanEntity;
import com.entity.view.YunweizhichirenyuanView;

import com.service.YunweizhichirenyuanService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 运维支持人员
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-19 15:57:37
 */
@RestController
@RequestMapping("/yunweizhichirenyuan")
public class YunweizhichirenyuanController {
    @Autowired
    private YunweizhichirenyuanService yunweizhichirenyuanService;







	@Autowired
	private TokenService tokenService;

	/**
	 * 登录
	 */
	@IgnoreAuth
	@RequestMapping(value = "/login")
	public R login(String username, String password, String captcha, HttpServletRequest request) {
		// 根据登录查询用户信息
        YunweizhichirenyuanEntity u = yunweizhichirenyuanService.selectOne(new EntityWrapper<YunweizhichirenyuanEntity>().eq("yunweizhanghao", username));
        // 判断用户锁定状态
        if(u!=null && u.getStatus().intValue()==1) {
            //返回已锁定提示
            return R.error("账号已锁定，请联系管理员。");
        }
        if(u==null || !u.getMima().equals(password)) {
            //账号或密码不正确提示
			return R.error("账号或密码不正确");
		}
        // 获取登录token
        String token = tokenService.generateToken(u.getId(), username,"yunweizhichirenyuan",  "管理员" );
        //返回token
		return R.ok().put("token", token);
	}



	/**
     * 注册
     */
	@IgnoreAuth
    @RequestMapping("/register")
    public R register(@RequestBody YunweizhichirenyuanEntity yunweizhichirenyuan){
    	//ValidatorUtils.validateEntity(yunweizhichirenyuan);
        //根据登录账号获取用户信息判断是否存在该用户，否则返回错误信息
    	YunweizhichirenyuanEntity u = yunweizhichirenyuanService.selectOne(new EntityWrapper<YunweizhichirenyuanEntity>().eq("yunweizhanghao", yunweizhichirenyuan.getYunweizhanghao()));
		if(u!=null) {
			return R.error("注册用户已存在");
		}
        //判断是否存在相同运维账号，否则返回错误信息
        if(yunweizhichirenyuanService.selectCount(new EntityWrapper<YunweizhichirenyuanEntity>().eq("yunweizhanghao", yunweizhichirenyuan.getYunweizhanghao()))>0) {
            return R.error("运维账号已存在");
        }
		Long uId = new Date().getTime();
		yunweizhichirenyuan.setId(uId);
        //保存用户
        yunweizhichirenyuanService.insert(yunweizhichirenyuan);
        return R.ok();
    }



	/**
	 * 退出
	 */
	@RequestMapping("/logout")
	public R logout(HttpServletRequest request) {
		request.getSession().invalidate();
		return R.ok("退出成功");
	}

	/**
     * 获取用户的session用户信息
     */
    @RequestMapping("/session")
    public R getCurrUser(HttpServletRequest request){
    	Long id = (Long)request.getSession().getAttribute("userId");
        YunweizhichirenyuanEntity u = yunweizhichirenyuanService.selectById(id);
        return R.ok().put("data", u);
    }

    /**
     * 密码重置
     */
    @IgnoreAuth
	@RequestMapping(value = "/resetPass")
    public R resetPass(String username, HttpServletRequest request){
    	//根据登录账号判断是否存在用户信息，否则返回错误信息
        YunweizhichirenyuanEntity u = yunweizhichirenyuanService.selectOne(new EntityWrapper<YunweizhichirenyuanEntity>().eq("yunweizhanghao", username));
    	if(u==null) {
    		return R.error("账号不存在");
    	}
        //重置密码为123456
        u.setMima("123456");
        yunweizhichirenyuanService.updateById(u);
        return R.ok("密码已重置为：123456");
    }

    /**
     * 获取账号列表
     */
    @RequestMapping("/accountList")
    public R getAccountList(@RequestParam Map<String, Object> params,YunweizhichirenyuanEntity yunweizhichirenyuan){
        EntityWrapper<YunweizhichirenyuanEntity> ew = new EntityWrapper<YunweizhichirenyuanEntity>();
        Wrapper<YunweizhichirenyuanEntity> wrapper =MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yunweizhichirenyuan), params), params);
        List<Map> list = yunweizhichirenyuanService.selectList(wrapper).stream().map(v -> {
            Map<String, Object> map = new HashMap<>();
            map.put("id", v.getId());
            map.put("account", v.getYunweizhanghao());
            return map;
        }).collect(Collectors.toList());
        return R.ok().put("data", list);
    }






    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,YunweizhichirenyuanEntity yunweizhichirenyuan,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<YunweizhichirenyuanEntity> ew = new EntityWrapper<YunweizhichirenyuanEntity>();


        //查询结果
		PageUtils page = yunweizhichirenyuanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yunweizhichirenyuan), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }


    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,YunweizhichirenyuanEntity yunweizhichirenyuan,
                @RequestParam(required = false) Double statusstart,
                @RequestParam(required = false) Double statusend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<YunweizhichirenyuanEntity> ew = new EntityWrapper<YunweizhichirenyuanEntity>();
        if(statusstart!=null) ew.ge("status", statusstart);
        if(statusend!=null) ew.le("status", statusend);

        //查询结果
		PageUtils page = yunweizhichirenyuanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yunweizhichirenyuan), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( YunweizhichirenyuanEntity yunweizhichirenyuan){
       	EntityWrapper<YunweizhichirenyuanEntity> ew = new EntityWrapper<YunweizhichirenyuanEntity>();
      	ew.allEq(MPUtil.allEQMapPre( yunweizhichirenyuan, "yunweizhichirenyuan"));
        return R.ok().put("data", yunweizhichirenyuanService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(YunweizhichirenyuanEntity yunweizhichirenyuan){
        EntityWrapper< YunweizhichirenyuanEntity> ew = new EntityWrapper< YunweizhichirenyuanEntity>();
 		ew.allEq(MPUtil.allEQMapPre( yunweizhichirenyuan, "yunweizhichirenyuan"));
		YunweizhichirenyuanView yunweizhichirenyuanView =  yunweizhichirenyuanService.selectView(ew);
		return R.ok("查询运维支持人员成功").put("data", yunweizhichirenyuanView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        YunweizhichirenyuanEntity yunweizhichirenyuan = yunweizhichirenyuanService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(yunweizhichirenyuan,deSens);
        return R.ok().put("data", yunweizhichirenyuan);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        YunweizhichirenyuanEntity yunweizhichirenyuan = yunweizhichirenyuanService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(yunweizhichirenyuan,deSens);
        return R.ok().put("data", yunweizhichirenyuan);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody YunweizhichirenyuanEntity yunweizhichirenyuan, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(yunweizhichirenyuanService.selectCount(new EntityWrapper<YunweizhichirenyuanEntity>().eq("yunweizhanghao", yunweizhichirenyuan.getYunweizhanghao()))>0) {
            return R.error("运维账号已存在");
        }
        //ValidatorUtils.validateEntity(yunweizhichirenyuan);
        //验证账号唯一性，否则返回错误信息
        YunweizhichirenyuanEntity u = yunweizhichirenyuanService.selectOne(new EntityWrapper<YunweizhichirenyuanEntity>().eq("yunweizhanghao", yunweizhichirenyuan.getYunweizhanghao()));
        if(u!=null) {
            return R.error("用户已存在");
        }
    	yunweizhichirenyuan.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
		yunweizhichirenyuan.setId(new Date().getTime());
        yunweizhichirenyuanService.insert(yunweizhichirenyuan);
        return R.ok().put("data",yunweizhichirenyuan.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody YunweizhichirenyuanEntity yunweizhichirenyuan, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(yunweizhichirenyuanService.selectCount(new EntityWrapper<YunweizhichirenyuanEntity>().eq("yunweizhanghao", yunweizhichirenyuan.getYunweizhanghao()))>0) {
            return R.error("运维账号已存在");
        }
        //ValidatorUtils.validateEntity(yunweizhichirenyuan);
        //验证账号唯一性，否则返回错误信息
        YunweizhichirenyuanEntity u = yunweizhichirenyuanService.selectOne(new EntityWrapper<YunweizhichirenyuanEntity>().eq("yunweizhanghao", yunweizhichirenyuan.getYunweizhanghao()));
        if(u!=null) {
            return R.error("用户已存在");
        }
    	yunweizhichirenyuan.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
		yunweizhichirenyuan.setId(new Date().getTime());
        yunweizhichirenyuanService.insert(yunweizhichirenyuan);
        return R.ok().put("data",yunweizhichirenyuan.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody YunweizhichirenyuanEntity yunweizhichirenyuan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(yunweizhichirenyuan);
        //验证字段唯一性，否则返回错误信息
        if(yunweizhichirenyuanService.selectCount(new EntityWrapper<YunweizhichirenyuanEntity>().ne("id", yunweizhichirenyuan.getId()).eq("yunweizhanghao", yunweizhichirenyuan.getYunweizhanghao()))>0) {
            return R.error("运维账号已存在");
        }
        //全部更新
        yunweizhichirenyuanService.updateById(yunweizhichirenyuan);
        if(null!=yunweizhichirenyuan.getYunweizhanghao())
        {
            // 修改token
            TokenEntity tokenEntity = new TokenEntity();
            tokenEntity.setUsername(yunweizhichirenyuan.getYunweizhanghao());
            tokenService.update(tokenEntity, new EntityWrapper<TokenEntity>().eq("userid", yunweizhichirenyuan.getId()));
        }
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        yunweizhichirenyuanService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
