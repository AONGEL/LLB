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

import com.entity.LinshifangkeEntity;
import com.entity.view.LinshifangkeView;

import com.service.LinshifangkeService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 临时访客
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-19 15:57:37
 */
@RestController
@RequestMapping("/linshifangke")
public class LinshifangkeController {
    @Autowired
    private LinshifangkeService linshifangkeService;







	@Autowired
	private TokenService tokenService;

	/**
	 * 登录
	 */
	@IgnoreAuth
	@RequestMapping(value = "/login")
	public R login(String username, String password, String captcha, HttpServletRequest request) {
		// 根据登录查询用户信息
        LinshifangkeEntity u = linshifangkeService.selectOne(new EntityWrapper<LinshifangkeEntity>().eq("fangkezhanghao", username));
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
        String token = tokenService.generateToken(u.getId(), username,"linshifangke",  "临时访客" );
        //返回token
		return R.ok().put("token", token);
	}



	/**
     * 注册
     */
	@IgnoreAuth
    @RequestMapping("/register")
    public R register(@RequestBody LinshifangkeEntity linshifangke){
    	//ValidatorUtils.validateEntity(linshifangke);
        //根据登录账号获取用户信息判断是否存在该用户，否则返回错误信息
    	LinshifangkeEntity u = linshifangkeService.selectOne(new EntityWrapper<LinshifangkeEntity>().eq("fangkezhanghao", linshifangke.getFangkezhanghao()));
		if(u!=null) {
			return R.error("注册用户已存在");
		}
        //判断是否存在相同访客账号，否则返回错误信息
        if(linshifangkeService.selectCount(new EntityWrapper<LinshifangkeEntity>().eq("fangkezhanghao", linshifangke.getFangkezhanghao()))>0) {
            return R.error("访客账号已存在");
        }
		Long uId = new Date().getTime();
		linshifangke.setId(uId);
        //保存用户
        linshifangkeService.insert(linshifangke);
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
        LinshifangkeEntity u = linshifangkeService.selectById(id);
        return R.ok().put("data", u);
    }

    /**
     * 密码重置
     */
    @IgnoreAuth
	@RequestMapping(value = "/resetPass")
    public R resetPass(String username, HttpServletRequest request){
    	//根据登录账号判断是否存在用户信息，否则返回错误信息
        LinshifangkeEntity u = linshifangkeService.selectOne(new EntityWrapper<LinshifangkeEntity>().eq("fangkezhanghao", username));
    	if(u==null) {
    		return R.error("账号不存在");
    	}
        //重置密码为123456
        u.setMima("123456");
        linshifangkeService.updateById(u);
        return R.ok("密码已重置为：123456");
    }

    /**
     * 获取账号列表
     */
    @RequestMapping("/accountList")
    public R getAccountList(@RequestParam Map<String, Object> params,LinshifangkeEntity linshifangke){
        EntityWrapper<LinshifangkeEntity> ew = new EntityWrapper<LinshifangkeEntity>();
        Wrapper<LinshifangkeEntity> wrapper =MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, linshifangke), params), params);
        List<Map> list = linshifangkeService.selectList(wrapper).stream().map(v -> {
            Map<String, Object> map = new HashMap<>();
            map.put("id", v.getId());
            map.put("account", v.getFangkezhanghao());
            return map;
        }).collect(Collectors.toList());
        return R.ok().put("data", list);
    }






    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,LinshifangkeEntity linshifangke,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<LinshifangkeEntity> ew = new EntityWrapper<LinshifangkeEntity>();


        //查询结果
		PageUtils page = linshifangkeService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, linshifangke), params), params));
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
    public R list(@RequestParam Map<String, Object> params,LinshifangkeEntity linshifangke,
                @RequestParam(required = false) Double statusstart,
                @RequestParam(required = false) Double statusend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<LinshifangkeEntity> ew = new EntityWrapper<LinshifangkeEntity>();
        if(statusstart!=null) ew.ge("status", statusstart);
        if(statusend!=null) ew.le("status", statusend);

        //查询结果
		PageUtils page = linshifangkeService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, linshifangke), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( LinshifangkeEntity linshifangke){
       	EntityWrapper<LinshifangkeEntity> ew = new EntityWrapper<LinshifangkeEntity>();
      	ew.allEq(MPUtil.allEQMapPre( linshifangke, "linshifangke"));
        return R.ok().put("data", linshifangkeService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(LinshifangkeEntity linshifangke){
        EntityWrapper< LinshifangkeEntity> ew = new EntityWrapper< LinshifangkeEntity>();
 		ew.allEq(MPUtil.allEQMapPre( linshifangke, "linshifangke"));
		LinshifangkeView linshifangkeView =  linshifangkeService.selectView(ew);
		return R.ok("查询临时访客成功").put("data", linshifangkeView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        LinshifangkeEntity linshifangke = linshifangkeService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(linshifangke,deSens);
        return R.ok().put("data", linshifangke);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        LinshifangkeEntity linshifangke = linshifangkeService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(linshifangke,deSens);
        return R.ok().put("data", linshifangke);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody LinshifangkeEntity linshifangke, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(linshifangkeService.selectCount(new EntityWrapper<LinshifangkeEntity>().eq("fangkezhanghao", linshifangke.getFangkezhanghao()))>0) {
            return R.error("访客账号已存在");
        }
        //ValidatorUtils.validateEntity(linshifangke);
        //验证账号唯一性，否则返回错误信息
        LinshifangkeEntity u = linshifangkeService.selectOne(new EntityWrapper<LinshifangkeEntity>().eq("fangkezhanghao", linshifangke.getFangkezhanghao()));
        if(u!=null) {
            return R.error("用户已存在");
        }
    	linshifangke.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
		linshifangke.setId(new Date().getTime());
        linshifangkeService.insert(linshifangke);
        return R.ok().put("data",linshifangke.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody LinshifangkeEntity linshifangke, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(linshifangkeService.selectCount(new EntityWrapper<LinshifangkeEntity>().eq("fangkezhanghao", linshifangke.getFangkezhanghao()))>0) {
            return R.error("访客账号已存在");
        }
        //ValidatorUtils.validateEntity(linshifangke);
        //验证账号唯一性，否则返回错误信息
        LinshifangkeEntity u = linshifangkeService.selectOne(new EntityWrapper<LinshifangkeEntity>().eq("fangkezhanghao", linshifangke.getFangkezhanghao()));
        if(u!=null) {
            return R.error("用户已存在");
        }
    	linshifangke.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
		linshifangke.setId(new Date().getTime());
        linshifangkeService.insert(linshifangke);
        return R.ok().put("data",linshifangke.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody LinshifangkeEntity linshifangke, HttpServletRequest request){
        //ValidatorUtils.validateEntity(linshifangke);
        //验证字段唯一性，否则返回错误信息
        if(linshifangkeService.selectCount(new EntityWrapper<LinshifangkeEntity>().ne("id", linshifangke.getId()).eq("fangkezhanghao", linshifangke.getFangkezhanghao()))>0) {
            return R.error("访客账号已存在");
        }
        //全部更新
        linshifangkeService.updateById(linshifangke);
        if(null!=linshifangke.getFangkezhanghao())
        {
            // 修改token
            TokenEntity tokenEntity = new TokenEntity();
            tokenEntity.setUsername(linshifangke.getFangkezhanghao());
            tokenService.update(tokenEntity, new EntityWrapper<TokenEntity>().eq("userid", linshifangke.getId()));
        }
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        linshifangkeService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
