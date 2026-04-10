package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.LinshifangkeEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.LinshifangkeVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.LinshifangkeView;


/**
 * 临时访客
 *
 * @author 
 * @email 
 * @date 2026-03-19 15:57:37
 */
public interface LinshifangkeService extends IService<LinshifangkeEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<LinshifangkeVO> selectListVO(Wrapper<LinshifangkeEntity> wrapper);
   	
   	LinshifangkeVO selectVO(@Param("ew") Wrapper<LinshifangkeEntity> wrapper);
   	
   	List<LinshifangkeView> selectListView(Wrapper<LinshifangkeEntity> wrapper);
   	
   	LinshifangkeView selectView(@Param("ew") Wrapper<LinshifangkeEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<LinshifangkeEntity> wrapper);

   	

}

