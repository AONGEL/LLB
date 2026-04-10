package com.dao;

import com.entity.ChangjingguanliEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.ChangjingguanliVO;
import com.entity.view.ChangjingguanliView;


/**
 * 场景管理
 * 
 * @author 
 * @email 
 * @date 2026-03-19 15:57:37
 */
public interface ChangjingguanliDao extends BaseMapper<ChangjingguanliEntity> {
	
	List<ChangjingguanliVO> selectListVO(@Param("ew") Wrapper<ChangjingguanliEntity> wrapper);
	
	ChangjingguanliVO selectVO(@Param("ew") Wrapper<ChangjingguanliEntity> wrapper);
	
	List<ChangjingguanliView> selectListView(@Param("ew") Wrapper<ChangjingguanliEntity> wrapper);

	List<ChangjingguanliView> selectListView(Pagination page,@Param("ew") Wrapper<ChangjingguanliEntity> wrapper);

	
	ChangjingguanliView selectView(@Param("ew") Wrapper<ChangjingguanliEntity> wrapper);
	

}
