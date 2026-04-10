package com.dao;

import com.entity.YunweizhichirenyuanEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.YunweizhichirenyuanVO;
import com.entity.view.YunweizhichirenyuanView;


/**
 * 运维支持人员
 * 
 * @author 
 * @email 
 * @date 2026-03-19 15:57:37
 */
public interface YunweizhichirenyuanDao extends BaseMapper<YunweizhichirenyuanEntity> {
	
	List<YunweizhichirenyuanVO> selectListVO(@Param("ew") Wrapper<YunweizhichirenyuanEntity> wrapper);
	
	YunweizhichirenyuanVO selectVO(@Param("ew") Wrapper<YunweizhichirenyuanEntity> wrapper);
	
	List<YunweizhichirenyuanView> selectListView(@Param("ew") Wrapper<YunweizhichirenyuanEntity> wrapper);

	List<YunweizhichirenyuanView> selectListView(Pagination page,@Param("ew") Wrapper<YunweizhichirenyuanEntity> wrapper);

	
	YunweizhichirenyuanView selectView(@Param("ew") Wrapper<YunweizhichirenyuanEntity> wrapper);
	

}
