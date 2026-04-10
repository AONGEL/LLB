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

import com.entity.ShebeiwentifankuiEntity;
import com.entity.view.ShebeiwentifankuiView;

import com.service.ShebeiwentifankuiService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 设备问题反馈
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-19 15:57:38
 */
@RestController
@RequestMapping("/shebeiwentifankui")
public class ShebeiwentifankuiController {
    @Autowired
    private ShebeiwentifankuiService shebeiwentifankuiService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ShebeiwentifankuiEntity shebeiwentifankui,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date fankuishijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date fankuishijianend,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("jiatingchengyuan")) {
			shebeiwentifankui.setChengyuanzhanghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("linshifangke")) {
			shebeiwentifankui.setFangkezhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<ShebeiwentifankuiEntity> ew = new EntityWrapper<ShebeiwentifankuiEntity>();
        if(fankuishijianstart!=null) ew.ge("fankuishijian", fankuishijianstart);
        if(fankuishijianend!=null) ew.le("fankuishijian", fankuishijianend);


        //查询结果
		PageUtils page = shebeiwentifankuiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, shebeiwentifankui), params), params));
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
    public R list(@RequestParam Map<String, Object> params,ShebeiwentifankuiEntity shebeiwentifankui,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date fankuishijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date fankuishijianend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<ShebeiwentifankuiEntity> ew = new EntityWrapper<ShebeiwentifankuiEntity>();
        if(fankuishijianstart!=null) ew.ge("fankuishijian", fankuishijianstart);
        if(fankuishijianend!=null) ew.le("fankuishijian", fankuishijianend);

        //查询结果
		PageUtils page = shebeiwentifankuiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, shebeiwentifankui), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ShebeiwentifankuiEntity shebeiwentifankui){
       	EntityWrapper<ShebeiwentifankuiEntity> ew = new EntityWrapper<ShebeiwentifankuiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( shebeiwentifankui, "shebeiwentifankui"));
        return R.ok().put("data", shebeiwentifankuiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ShebeiwentifankuiEntity shebeiwentifankui){
        EntityWrapper< ShebeiwentifankuiEntity> ew = new EntityWrapper< ShebeiwentifankuiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( shebeiwentifankui, "shebeiwentifankui"));
		ShebeiwentifankuiView shebeiwentifankuiView =  shebeiwentifankuiService.selectView(ew);
		return R.ok("查询设备问题反馈成功").put("data", shebeiwentifankuiView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ShebeiwentifankuiEntity shebeiwentifankui = shebeiwentifankuiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(shebeiwentifankui,deSens);
        return R.ok().put("data", shebeiwentifankui);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ShebeiwentifankuiEntity shebeiwentifankui = shebeiwentifankuiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(shebeiwentifankui,deSens);
        return R.ok().put("data", shebeiwentifankui);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ShebeiwentifankuiEntity shebeiwentifankui, HttpServletRequest request){
        //ValidatorUtils.validateEntity(shebeiwentifankui);
        shebeiwentifankuiService.insert(shebeiwentifankui);
        return R.ok().put("data",shebeiwentifankui.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ShebeiwentifankuiEntity shebeiwentifankui, HttpServletRequest request){
        //ValidatorUtils.validateEntity(shebeiwentifankui);
        shebeiwentifankuiService.insert(shebeiwentifankui);
        return R.ok().put("data",shebeiwentifankui.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ShebeiwentifankuiEntity shebeiwentifankui, HttpServletRequest request){
        //ValidatorUtils.validateEntity(shebeiwentifankui);
        //全部更新
        shebeiwentifankuiService.updateById(shebeiwentifankui);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<ShebeiwentifankuiEntity> list = new ArrayList<ShebeiwentifankuiEntity>();
        for(Long id : ids) {
            ShebeiwentifankuiEntity shebeiwentifankui = shebeiwentifankuiService.selectById(id);
            shebeiwentifankui.setSfsh(sfsh);
            shebeiwentifankui.setShhf(shhf);
            list.add(shebeiwentifankui);
        }
        shebeiwentifankuiService.updateBatchById(list);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        shebeiwentifankuiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
