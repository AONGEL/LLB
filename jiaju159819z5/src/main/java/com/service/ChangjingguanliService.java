package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.ChangjingguanliEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.ChangjingguanliVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.ChangjingguanliView;


/**
 * 场景管理
 *
 * @author 
 * @email 
 * @date 2026-03-19 15:57:37
 */
public interface ChangjingguanliService extends IService<ChangjingguanliEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ChangjingguanliVO> selectListVO(Wrapper<ChangjingguanliEntity> wrapper);
   	
   	ChangjingguanliVO selectVO(@Param("ew") Wrapper<ChangjingguanliEntity> wrapper);
   	
   	List<ChangjingguanliView> selectListView(Wrapper<ChangjingguanliEntity> wrapper);
   	
   	ChangjingguanliView selectView(@Param("ew") Wrapper<ChangjingguanliEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ChangjingguanliEntity> wrapper);

   	

}

