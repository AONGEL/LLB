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


import com.dao.ShebeiwentifankuiDao;
import com.entity.ShebeiwentifankuiEntity;
import com.service.ShebeiwentifankuiService;
import com.entity.vo.ShebeiwentifankuiVO;
import com.entity.view.ShebeiwentifankuiView;

@Service("shebeiwentifankuiService")
public class ShebeiwentifankuiServiceImpl extends ServiceImpl<ShebeiwentifankuiDao, ShebeiwentifankuiEntity> implements ShebeiwentifankuiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ShebeiwentifankuiEntity> page = this.selectPage(
                new Query<ShebeiwentifankuiEntity>(params).getPage(),
                new EntityWrapper<ShebeiwentifankuiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ShebeiwentifankuiEntity> wrapper) {
		  Page<ShebeiwentifankuiView> page =new Query<ShebeiwentifankuiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<ShebeiwentifankuiVO> selectListVO(Wrapper<ShebeiwentifankuiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ShebeiwentifankuiVO selectVO(Wrapper<ShebeiwentifankuiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ShebeiwentifankuiView> selectListView(Wrapper<ShebeiwentifankuiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ShebeiwentifankuiView selectView(Wrapper<ShebeiwentifankuiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
