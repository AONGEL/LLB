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


import com.dao.ShebeiguzhangpaichaDao;
import com.entity.ShebeiguzhangpaichaEntity;
import com.service.ShebeiguzhangpaichaService;
import com.entity.vo.ShebeiguzhangpaichaVO;
import com.entity.view.ShebeiguzhangpaichaView;

@Service("shebeiguzhangpaichaService")
public class ShebeiguzhangpaichaServiceImpl extends ServiceImpl<ShebeiguzhangpaichaDao, ShebeiguzhangpaichaEntity> implements ShebeiguzhangpaichaService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ShebeiguzhangpaichaEntity> page = this.selectPage(
                new Query<ShebeiguzhangpaichaEntity>(params).getPage(),
                new EntityWrapper<ShebeiguzhangpaichaEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ShebeiguzhangpaichaEntity> wrapper) {
		  Page<ShebeiguzhangpaichaView> page =new Query<ShebeiguzhangpaichaView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<ShebeiguzhangpaichaVO> selectListVO(Wrapper<ShebeiguzhangpaichaEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ShebeiguzhangpaichaVO selectVO(Wrapper<ShebeiguzhangpaichaEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ShebeiguzhangpaichaView> selectListView(Wrapper<ShebeiguzhangpaichaEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ShebeiguzhangpaichaView selectView(Wrapper<ShebeiguzhangpaichaEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
