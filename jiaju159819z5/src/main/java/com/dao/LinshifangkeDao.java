package com.dao;

import com.entity.LinshifangkeEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.LinshifangkeVO;
import com.entity.view.LinshifangkeView;


/**
 * 临时访客
 * 
 * @author 
 * @email 
 * @date 2026-03-19 15:57:37
 */
public interface LinshifangkeDao extends BaseMapper<LinshifangkeEntity> {
	
	List<LinshifangkeVO> selectListVO(@Param("ew") Wrapper<LinshifangkeEntity> wrapper);
	
	LinshifangkeVO selectVO(@Param("ew") Wrapper<LinshifangkeEntity> wrapper);
	
	List<LinshifangkeView> selectListView(@Param("ew") Wrapper<LinshifangkeEntity> wrapper);

	List<LinshifangkeView> selectListView(Pagination page,@Param("ew") Wrapper<LinshifangkeEntity> wrapper);

	
	LinshifangkeView selectView(@Param("ew") Wrapper<LinshifangkeEntity> wrapper);
	

}
