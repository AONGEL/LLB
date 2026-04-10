package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.ChangjingchufaEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.ChangjingchufaVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.ChangjingchufaView;


/**
 * 场景触发
 *
 * @author 
 * @email 
 * @date 2026-03-19 15:57:37
 */
public interface ChangjingchufaService extends IService<ChangjingchufaEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ChangjingchufaVO> selectListVO(Wrapper<ChangjingchufaEntity> wrapper);
   	
   	ChangjingchufaVO selectVO(@Param("ew") Wrapper<ChangjingchufaEntity> wrapper);
   	
   	List<ChangjingchufaView> selectListView(Wrapper<ChangjingchufaEntity> wrapper);
   	
   	ChangjingchufaView selectView(@Param("ew") Wrapper<ChangjingchufaEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ChangjingchufaEntity> wrapper);

   	

}

