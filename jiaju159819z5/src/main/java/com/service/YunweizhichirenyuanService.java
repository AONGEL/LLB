package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.YunweizhichirenyuanEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.YunweizhichirenyuanVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.YunweizhichirenyuanView;


/**
 * 运维支持人员
 *
 * @author 
 * @email 
 * @date 2026-03-19 15:57:37
 */
public interface YunweizhichirenyuanService extends IService<YunweizhichirenyuanEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<YunweizhichirenyuanVO> selectListVO(Wrapper<YunweizhichirenyuanEntity> wrapper);
   	
   	YunweizhichirenyuanVO selectVO(@Param("ew") Wrapper<YunweizhichirenyuanEntity> wrapper);
   	
   	List<YunweizhichirenyuanView> selectListView(Wrapper<YunweizhichirenyuanEntity> wrapper);
   	
   	YunweizhichirenyuanView selectView(@Param("ew") Wrapper<YunweizhichirenyuanEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<YunweizhichirenyuanEntity> wrapper);

   	

}

