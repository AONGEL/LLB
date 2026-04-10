package com.dao;

import com.entity.ShebeiguzhangpaichaEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.ShebeiguzhangpaichaVO;
import com.entity.view.ShebeiguzhangpaichaView;


/**
 * 设备故障排查
 * 
 * @author 
 * @email 
 * @date 2026-03-19 15:57:38
 */
public interface ShebeiguzhangpaichaDao extends BaseMapper<ShebeiguzhangpaichaEntity> {
	
	List<ShebeiguzhangpaichaVO> selectListVO(@Param("ew") Wrapper<ShebeiguzhangpaichaEntity> wrapper);
	
	ShebeiguzhangpaichaVO selectVO(@Param("ew") Wrapper<ShebeiguzhangpaichaEntity> wrapper);
	
	List<ShebeiguzhangpaichaView> selectListView(@Param("ew") Wrapper<ShebeiguzhangpaichaEntity> wrapper);

	List<ShebeiguzhangpaichaView> selectListView(Pagination page,@Param("ew") Wrapper<ShebeiguzhangpaichaEntity> wrapper);

	
	ShebeiguzhangpaichaView selectView(@Param("ew") Wrapper<ShebeiguzhangpaichaEntity> wrapper);
	

}
