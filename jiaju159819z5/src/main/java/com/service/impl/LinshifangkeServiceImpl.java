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


import com.dao.LinshifangkeDao;
import com.entity.LinshifangkeEntity;
import com.service.LinshifangkeService;
import com.entity.vo.LinshifangkeVO;
import com.entity.view.LinshifangkeView;

@Service("linshifangkeService")
public class LinshifangkeServiceImpl extends ServiceImpl<LinshifangkeDao, LinshifangkeEntity> implements LinshifangkeService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<LinshifangkeEntity> page = this.selectPage(
                new Query<LinshifangkeEntity>(params).getPage(),
                new EntityWrapper<LinshifangkeEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<LinshifangkeEntity> wrapper) {
		  Page<LinshifangkeView> page =new Query<LinshifangkeView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<LinshifangkeVO> selectListVO(Wrapper<LinshifangkeEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public LinshifangkeVO selectVO(Wrapper<LinshifangkeEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<LinshifangkeView> selectListView(Wrapper<LinshifangkeEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public LinshifangkeView selectView(Wrapper<LinshifangkeEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
