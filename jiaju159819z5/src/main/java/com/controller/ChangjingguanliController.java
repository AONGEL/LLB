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

import com.entity.ChangjingguanliEntity;
import com.entity.view.ChangjingguanliView;

import com.service.ChangjingguanliService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 场景管理
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-19 15:57:37
 */
@RestController
@RequestMapping("/changjingguanli")
public class ChangjingguanliController {
    @Autowired
    private ChangjingguanliService changjingguanliService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ChangjingguanliEntity changjingguanli,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<ChangjingguanliEntity> ew = new EntityWrapper<ChangjingguanliEntity>();


        //查询结果
		PageUtils page = changjingguanliService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, changjingguanli), params), params));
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
    public R list(@RequestParam Map<String, Object> params,ChangjingguanliEntity changjingguanli,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<ChangjingguanliEntity> ew = new EntityWrapper<ChangjingguanliEntity>();

        //查询结果
		PageUtils page = changjingguanliService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, changjingguanli), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ChangjingguanliEntity changjingguanli){
       	EntityWrapper<ChangjingguanliEntity> ew = new EntityWrapper<ChangjingguanliEntity>();
      	ew.allEq(MPUtil.allEQMapPre( changjingguanli, "changjingguanli"));
        return R.ok().put("data", changjingguanliService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ChangjingguanliEntity changjingguanli){
        EntityWrapper< ChangjingguanliEntity> ew = new EntityWrapper< ChangjingguanliEntity>();
 		ew.allEq(MPUtil.allEQMapPre( changjingguanli, "changjingguanli"));
		ChangjingguanliView changjingguanliView =  changjingguanliService.selectView(ew);
		return R.ok("查询场景管理成功").put("data", changjingguanliView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ChangjingguanliEntity changjingguanli = changjingguanliService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(changjingguanli,deSens);
        return R.ok().put("data", changjingguanli);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ChangjingguanliEntity changjingguanli = changjingguanliService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(changjingguanli,deSens);
        return R.ok().put("data", changjingguanli);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ChangjingguanliEntity changjingguanli, HttpServletRequest request){
        //ValidatorUtils.validateEntity(changjingguanli);
        changjingguanliService.insert(changjingguanli);
        return R.ok().put("data",changjingguanli.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ChangjingguanliEntity changjingguanli, HttpServletRequest request){
        //ValidatorUtils.validateEntity(changjingguanli);
        changjingguanliService.insert(changjingguanli);
        return R.ok().put("data",changjingguanli.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ChangjingguanliEntity changjingguanli, HttpServletRequest request){
        //ValidatorUtils.validateEntity(changjingguanli);
        //全部更新
        changjingguanliService.updateById(changjingguanli);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        changjingguanliService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
