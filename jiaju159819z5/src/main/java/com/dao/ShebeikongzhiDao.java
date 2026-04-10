package com.dao;

import com.entity.ShebeikongzhiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.ShebeikongzhiVO;
import com.entity.view.ShebeikongzhiView;


/**
 * 设备控制
 * 
 * @author 
 * @email 
 * @date 2026-03-19 15:57:37
 */
public interface ShebeikongzhiDao extends BaseMapper<ShebeikongzhiEntity> {
	
	List<ShebeikongzhiVO> selectListVO(@Param("ew") Wrapper<ShebeikongzhiEntity> wrapper);
	
	ShebeikongzhiVO selectVO(@Param("ew") Wrapper<ShebeikongzhiEntity> wrapper);
	
	List<ShebeikongzhiView> selectListView(@Param("ew") Wrapper<ShebeikongzhiEntity> wrapper);

	List<ShebeikongzhiView> selectListView(Pagination page,@Param("ew") Wrapper<ShebeikongzhiEntity> wrapper);

	
	ShebeikongzhiView selectView(@Param("ew") Wrapper<ShebeikongzhiEntity> wrapper);
	

}
