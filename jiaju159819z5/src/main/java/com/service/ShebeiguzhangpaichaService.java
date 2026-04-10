package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.ShebeiguzhangpaichaEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.ShebeiguzhangpaichaVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.ShebeiguzhangpaichaView;


/**
 * 设备故障排查
 *
 * @author 
 * @email 
 * @date 2026-03-19 15:57:38
 */
public interface ShebeiguzhangpaichaService extends IService<ShebeiguzhangpaichaEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ShebeiguzhangpaichaVO> selectListVO(Wrapper<ShebeiguzhangpaichaEntity> wrapper);
   	
   	ShebeiguzhangpaichaVO selectVO(@Param("ew") Wrapper<ShebeiguzhangpaichaEntity> wrapper);
   	
   	List<ShebeiguzhangpaichaView> selectListView(Wrapper<ShebeiguzhangpaichaEntity> wrapper);
   	
   	ShebeiguzhangpaichaView selectView(@Param("ew") Wrapper<ShebeiguzhangpaichaEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ShebeiguzhangpaichaEntity> wrapper);

   	

}

