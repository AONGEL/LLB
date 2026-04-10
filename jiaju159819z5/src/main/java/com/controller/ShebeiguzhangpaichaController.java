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

import com.entity.ShebeiguzhangpaichaEntity;
import com.entity.view.ShebeiguzhangpaichaView;

import com.service.ShebeiguzhangpaichaService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 设备故障排查
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-19 15:57:38
 */
@RestController
@RequestMapping("/shebeiguzhangpaicha")
public class ShebeiguzhangpaichaController {
    @Autowired
    private ShebeiguzhangpaichaService shebeiguzhangpaichaService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ShebeiguzhangpaichaEntity shebeiguzhangpaicha,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date fankuishijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date fankuishijianend,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("jiatingchengyuan")) {
			shebeiguzhangpaicha.setChengyuanzhanghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("linshifangke")) {
			shebeiguzhangpaicha.setFangkezhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<ShebeiguzhangpaichaEntity> ew = new EntityWrapper<ShebeiguzhangpaichaEntity>();
        if(fankuishijianstart!=null) ew.ge("fankuishijian", fankuishijianstart);
        if(fankuishijianend!=null) ew.le("fankuishijian", fankuishijianend);


        //查询结果
		PageUtils page = shebeiguzhangpaichaService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, shebeiguzhangpaicha), params), params));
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
    public R list(@RequestParam Map<String, Object> params,ShebeiguzhangpaichaEntity shebeiguzhangpaicha,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date fankuishijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date fankuishijianend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<ShebeiguzhangpaichaEntity> ew = new EntityWrapper<ShebeiguzhangpaichaEntity>();
        if(fankuishijianstart!=null) ew.ge("fankuishijian", fankuishijianstart);
        if(fankuishijianend!=null) ew.le("fankuishijian", fankuishijianend);

        //查询结果
		PageUtils page = shebeiguzhangpaichaService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, shebeiguzhangpaicha), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ShebeiguzhangpaichaEntity shebeiguzhangpaicha){
       	EntityWrapper<ShebeiguzhangpaichaEntity> ew = new EntityWrapper<ShebeiguzhangpaichaEntity>();
      	ew.allEq(MPUtil.allEQMapPre( shebeiguzhangpaicha, "shebeiguzhangpaicha"));
        return R.ok().put("data", shebeiguzhangpaichaService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ShebeiguzhangpaichaEntity shebeiguzhangpaicha){
        EntityWrapper< ShebeiguzhangpaichaEntity> ew = new EntityWrapper< ShebeiguzhangpaichaEntity>();
 		ew.allEq(MPUtil.allEQMapPre( shebeiguzhangpaicha, "shebeiguzhangpaicha"));
		ShebeiguzhangpaichaView shebeiguzhangpaichaView =  shebeiguzhangpaichaService.selectView(ew);
		return R.ok("查询设备故障排查成功").put("data", shebeiguzhangpaichaView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ShebeiguzhangpaichaEntity shebeiguzhangpaicha = shebeiguzhangpaichaService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(shebeiguzhangpaicha,deSens);
        return R.ok().put("data", shebeiguzhangpaicha);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ShebeiguzhangpaichaEntity shebeiguzhangpaicha = shebeiguzhangpaichaService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(shebeiguzhangpaicha,deSens);
        return R.ok().put("data", shebeiguzhangpaicha);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ShebeiguzhangpaichaEntity shebeiguzhangpaicha, HttpServletRequest request){
        //ValidatorUtils.validateEntity(shebeiguzhangpaicha);
        shebeiguzhangpaichaService.insert(shebeiguzhangpaicha);
        return R.ok().put("data",shebeiguzhangpaicha.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ShebeiguzhangpaichaEntity shebeiguzhangpaicha, HttpServletRequest request){
        //ValidatorUtils.validateEntity(shebeiguzhangpaicha);
        shebeiguzhangpaichaService.insert(shebeiguzhangpaicha);
        return R.ok().put("data",shebeiguzhangpaicha.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ShebeiguzhangpaichaEntity shebeiguzhangpaicha, HttpServletRequest request){
        //ValidatorUtils.validateEntity(shebeiguzhangpaicha);
        //全部更新
        shebeiguzhangpaichaService.updateById(shebeiguzhangpaicha);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        shebeiguzhangpaichaService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
