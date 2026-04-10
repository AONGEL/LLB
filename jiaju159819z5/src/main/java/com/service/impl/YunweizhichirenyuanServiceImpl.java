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


import com.dao.YunweizhichirenyuanDao;
import com.entity.YunweizhichirenyuanEntity;
import com.service.YunweizhichirenyuanService;
import com.entity.vo.YunweizhichirenyuanVO;
import com.entity.view.YunweizhichirenyuanView;

@Service("yunweizhichirenyuanService")
public class YunweizhichirenyuanServiceImpl extends ServiceImpl<YunweizhichirenyuanDao, YunweizhichirenyuanEntity> implements YunweizhichirenyuanService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<YunweizhichirenyuanEntity> page = this.selectPage(
                new Query<YunweizhichirenyuanEntity>(params).getPage(),
                new EntityWrapper<YunweizhichirenyuanEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<YunweizhichirenyuanEntity> wrapper) {
		  Page<YunweizhichirenyuanView> page =new Query<YunweizhichirenyuanView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<YunweizhichirenyuanVO> selectListVO(Wrapper<YunweizhichirenyuanEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public YunweizhichirenyuanVO selectVO(Wrapper<YunweizhichirenyuanEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<YunweizhichirenyuanView> selectListView(Wrapper<YunweizhichirenyuanEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public YunweizhichirenyuanView selectView(Wrapper<YunweizhichirenyuanEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
