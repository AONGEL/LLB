package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.ShebeikongzhiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.ShebeikongzhiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.ShebeikongzhiView;


/**
 * 设备控制
 *
 * @author 
 * @email 
 * @date 2026-03-19 15:57:37
 */
public interface ShebeikongzhiService extends IService<ShebeikongzhiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ShebeikongzhiVO> selectListVO(Wrapper<ShebeikongzhiEntity> wrapper);
   	
   	ShebeikongzhiVO selectVO(@Param("ew") Wrapper<ShebeikongzhiEntity> wrapper);
   	
   	List<ShebeikongzhiView> selectListView(Wrapper<ShebeikongzhiEntity> wrapper);
   	
   	ShebeikongzhiView selectView(@Param("ew") Wrapper<ShebeikongzhiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ShebeikongzhiEntity> wrapper);

   	

}

