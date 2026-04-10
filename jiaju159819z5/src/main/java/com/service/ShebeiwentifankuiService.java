package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.ShebeiwentifankuiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.ShebeiwentifankuiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.ShebeiwentifankuiView;


/**
 * 设备问题反馈
 *
 * @author 
 * @email 
 * @date 2026-03-19 15:57:38
 */
public interface ShebeiwentifankuiService extends IService<ShebeiwentifankuiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ShebeiwentifankuiVO> selectListVO(Wrapper<ShebeiwentifankuiEntity> wrapper);
   	
   	ShebeiwentifankuiVO selectVO(@Param("ew") Wrapper<ShebeiwentifankuiEntity> wrapper);
   	
   	List<ShebeiwentifankuiView> selectListView(Wrapper<ShebeiwentifankuiEntity> wrapper);
   	
   	ShebeiwentifankuiView selectView(@Param("ew") Wrapper<ShebeiwentifankuiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ShebeiwentifankuiEntity> wrapper);

   	

}

