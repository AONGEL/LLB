package com.dao;

import com.entity.ChangjingchufaEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.ChangjingchufaVO;
import com.entity.view.ChangjingchufaView;


/**
 * 场景触发
 * 
 * @author 
 * @email 
 * @date 2026-03-19 15:57:37
 */
public interface ChangjingchufaDao extends BaseMapper<ChangjingchufaEntity> {
	
	List<ChangjingchufaVO> selectListVO(@Param("ew") Wrapper<ChangjingchufaEntity> wrapper);
	
	ChangjingchufaVO selectVO(@Param("ew") Wrapper<ChangjingchufaEntity> wrapper);
	
	List<ChangjingchufaView> selectListView(@Param("ew") Wrapper<ChangjingchufaEntity> wrapper);

	List<ChangjingchufaView> selectListView(Pagination page,@Param("ew") Wrapper<ChangjingchufaEntity> wrapper);

	
	ChangjingchufaView selectView(@Param("ew") Wrapper<ChangjingchufaEntity> wrapper);
	

}
