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


import com.dao.ShebeikongzhiDao;
import com.entity.ShebeikongzhiEntity;
import com.service.ShebeikongzhiService;
import com.entity.vo.ShebeikongzhiVO;
import com.entity.view.ShebeikongzhiView;

@Service("shebeikongzhiService")
public class ShebeikongzhiServiceImpl extends ServiceImpl<ShebeikongzhiDao, ShebeikongzhiEntity> implements ShebeikongzhiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ShebeikongzhiEntity> page = this.selectPage(
                new Query<ShebeikongzhiEntity>(params).getPage(),
                new EntityWrapper<ShebeikongzhiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ShebeikongzhiEntity> wrapper) {
		  Page<ShebeikongzhiView> page =new Query<ShebeikongzhiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<ShebeikongzhiVO> selectListVO(Wrapper<ShebeikongzhiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ShebeikongzhiVO selectVO(Wrapper<ShebeikongzhiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ShebeikongzhiView> selectListView(Wrapper<ShebeikongzhiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ShebeikongzhiView selectView(Wrapper<ShebeikongzhiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
