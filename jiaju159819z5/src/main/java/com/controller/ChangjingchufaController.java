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

import com.entity.ChangjingchufaEntity;
import com.entity.view.ChangjingchufaView;

import com.service.ChangjingchufaService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 场景触发
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-19 15:57:37
 */
@RestController
@RequestMapping("/changjingchufa")
public class ChangjingchufaController {
    @Autowired
    private ChangjingchufaService changjingchufaService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ChangjingchufaEntity changjingchufa,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date chufashijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date chufashijianend,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("jiatingchengyuan")) {
			changjingchufa.setChengyuanzhanghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("linshifangke")) {
			changjingchufa.setFangkezhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<ChangjingchufaEntity> ew = new EntityWrapper<ChangjingchufaEntity>();
        if(chufashijianstart!=null) ew.ge("chufashijian", chufashijianstart);
        if(chufashijianend!=null) ew.le("chufashijian", chufashijianend);


        //查询结果
		PageUtils page = changjingchufaService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, changjingchufa), params), params));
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
    public R list(@RequestParam Map<String, Object> params,ChangjingchufaEntity changjingchufa,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date chufashijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date chufashijianend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<ChangjingchufaEntity> ew = new EntityWrapper<ChangjingchufaEntity>();
        if(chufashijianstart!=null) ew.ge("chufashijian", chufashijianstart);
        if(chufashijianend!=null) ew.le("chufashijian", chufashijianend);

        //查询结果
		PageUtils page = changjingchufaService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, changjingchufa), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ChangjingchufaEntity changjingchufa){
       	EntityWrapper<ChangjingchufaEntity> ew = new EntityWrapper<ChangjingchufaEntity>();
      	ew.allEq(MPUtil.allEQMapPre( changjingchufa, "changjingchufa"));
        return R.ok().put("data", changjingchufaService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ChangjingchufaEntity changjingchufa){
        EntityWrapper< ChangjingchufaEntity> ew = new EntityWrapper< ChangjingchufaEntity>();
 		ew.allEq(MPUtil.allEQMapPre( changjingchufa, "changjingchufa"));
		ChangjingchufaView changjingchufaView =  changjingchufaService.selectView(ew);
		return R.ok("查询场景触发成功").put("data", changjingchufaView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ChangjingchufaEntity changjingchufa = changjingchufaService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(changjingchufa,deSens);
        return R.ok().put("data", changjingchufa);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ChangjingchufaEntity changjingchufa = changjingchufaService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(changjingchufa,deSens);
        return R.ok().put("data", changjingchufa);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ChangjingchufaEntity changjingchufa, HttpServletRequest request){
        //ValidatorUtils.validateEntity(changjingchufa);
        changjingchufaService.insert(changjingchufa);
        return R.ok().put("data",changjingchufa.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ChangjingchufaEntity changjingchufa, HttpServletRequest request){
        //ValidatorUtils.validateEntity(changjingchufa);
        changjingchufaService.insert(changjingchufa);
        return R.ok().put("data",changjingchufa.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ChangjingchufaEntity changjingchufa, HttpServletRequest request){
        //ValidatorUtils.validateEntity(changjingchufa);
        //全部更新
        changjingchufaService.updateById(changjingchufa);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        changjingchufaService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
