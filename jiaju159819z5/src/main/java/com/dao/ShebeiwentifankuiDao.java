package com.dao;

import com.entity.ShebeiwentifankuiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.ShebeiwentifankuiVO;
import com.entity.view.ShebeiwentifankuiView;


/**
 * 设备问题反馈
 * 
 * @author 
 * @email 
 * @date 2026-03-19 15:57:38
 */
public interface ShebeiwentifankuiDao extends BaseMapper<ShebeiwentifankuiEntity> {
	
	List<ShebeiwentifankuiVO> selectListVO(@Param("ew") Wrapper<ShebeiwentifankuiEntity> wrapper);
	
	ShebeiwentifankuiVO selectVO(@Param("ew") Wrapper<ShebeiwentifankuiEntity> wrapper);
	
	List<ShebeiwentifankuiView> selectListView(@Param("ew") Wrapper<ShebeiwentifankuiEntity> wrapper);

	List<ShebeiwentifankuiView> selectListView(Pagination page,@Param("ew") Wrapper<ShebeiwentifankuiEntity> wrapper);

	
	ShebeiwentifankuiView selectView(@Param("ew") Wrapper<ShebeiwentifankuiEntity> wrapper);
	

}
