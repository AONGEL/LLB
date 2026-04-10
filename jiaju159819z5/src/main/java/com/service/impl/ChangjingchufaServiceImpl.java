package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.ChangjingchufaDao;
import com.entity.ChangjingchufaEntity;
import com.service.ChangjingchufaService;
import com.entity.vo.ChangjingchufaVO;
import com.entity.view.ChangjingchufaView;

@Service("changjingchufaService")
public class ChangjingchufaServiceImpl extends ServiceImpl<ChangjingchufaDao, ChangjingchufaEntity> implements ChangjingchufaService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ChangjingchufaEntity> page = this.selectPage(
                new Query<ChangjingchufaEntity>(params).getPage(),
                new EntityWrapper<ChangjingchufaEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ChangjingchufaEntity> wrapper) {
		  Page<ChangjingchufaView> page =new Query<ChangjingchufaView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<ChangjingchufaVO> selectListVO(Wrapper<ChangjingchufaEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ChangjingchufaVO selectVO(Wrapper<ChangjingchufaEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ChangjingchufaView> selectListView(Wrapper<ChangjingchufaEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ChangjingchufaView selectView(Wrapper<ChangjingchufaEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
