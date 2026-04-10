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

import com.entity.ShebeikongzhiEntity;
import com.entity.view.ShebeikongzhiView;

import com.service.ShebeikongzhiService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 设备控制
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-19 15:57:37
 */
@RestController
@RequestMapping("/shebeikongzhi")
public class ShebeikongzhiController {
    @Autowired
    private ShebeikongzhiService shebeikongzhiService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ShebeikongzhiEntity shebeikongzhi,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("jiatingchengyuan")) {
			shebeikongzhi.setChengyuanzhanghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("linshifangke")) {
			shebeikongzhi.setFangkezhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<ShebeikongzhiEntity> ew = new EntityWrapper<ShebeikongzhiEntity>();


        //查询结果
		PageUtils page = shebeikongzhiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, shebeikongzhi), params), params));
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
    public R list(@RequestParam Map<String, Object> params,ShebeikongzhiEntity shebeikongzhi,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date yunxingshijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date yunxingshijianend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date tingzhishijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date tingzhishijianend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<ShebeikongzhiEntity> ew = new EntityWrapper<ShebeikongzhiEntity>();
        if(yunxingshijianstart!=null) ew.ge("yunxingshijian", yunxingshijianstart);
        if(yunxingshijianend!=null) ew.le("yunxingshijian", yunxingshijianend);
        if(tingzhishijianstart!=null) ew.ge("tingzhishijian", tingzhishijianstart);
        if(tingzhishijianend!=null) ew.le("tingzhishijian", tingzhishijianend);

        //查询结果
		PageUtils page = shebeikongzhiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, shebeikongzhi), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ShebeikongzhiEntity shebeikongzhi){
       	EntityWrapper<ShebeikongzhiEntity> ew = new EntityWrapper<ShebeikongzhiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( shebeikongzhi, "shebeikongzhi"));
        return R.ok().put("data", shebeikongzhiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ShebeikongzhiEntity shebeikongzhi){
        EntityWrapper< ShebeikongzhiEntity> ew = new EntityWrapper< ShebeikongzhiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( shebeikongzhi, "shebeikongzhi"));
		ShebeikongzhiView shebeikongzhiView =  shebeikongzhiService.selectView(ew);
		return R.ok("查询设备控制成功").put("data", shebeikongzhiView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ShebeikongzhiEntity shebeikongzhi = shebeikongzhiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(shebeikongzhi,deSens);
        return R.ok().put("data", shebeikongzhi);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ShebeikongzhiEntity shebeikongzhi = shebeikongzhiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(shebeikongzhi,deSens);
        return R.ok().put("data", shebeikongzhi);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ShebeikongzhiEntity shebeikongzhi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(shebeikongzhi);
        shebeikongzhiService.insert(shebeikongzhi);
        return R.ok().put("data",shebeikongzhi.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ShebeikongzhiEntity shebeikongzhi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(shebeikongzhi);
        shebeikongzhiService.insert(shebeikongzhi);
        return R.ok().put("data",shebeikongzhi.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ShebeikongzhiEntity shebeikongzhi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(shebeikongzhi);
        //全部更新
        shebeikongzhiService.updateById(shebeikongzhi);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        shebeikongzhiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
