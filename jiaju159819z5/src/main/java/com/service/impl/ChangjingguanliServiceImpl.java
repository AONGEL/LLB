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


import com.dao.ChangjingguanliDao;
import com.entity.ChangjingguanliEntity;
import com.service.ChangjingguanliService;
import com.entity.vo.ChangjingguanliVO;
import com.entity.view.ChangjingguanliView;

@Service("changjingguanliService")
public class ChangjingguanliServiceImpl extends ServiceImpl<ChangjingguanliDao, ChangjingguanliEntity> implements ChangjingguanliService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ChangjingguanliEntity> page = this.selectPage(
                new Query<ChangjingguanliEntity>(params).getPage(),
                new EntityWrapper<ChangjingguanliEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ChangjingguanliEntity> wrapper) {
		  Page<ChangjingguanliView> page =new Query<ChangjingguanliView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<ChangjingguanliVO> selectListVO(Wrapper<ChangjingguanliEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ChangjingguanliVO selectVO(Wrapper<ChangjingguanliEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ChangjingguanliView> selectListView(Wrapper<ChangjingguanliEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ChangjingguanliView selectView(Wrapper<ChangjingguanliEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
