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


import com.dao.ChexiaoweixiuDao;
import com.entity.ChexiaoweixiuEntity;
import com.service.ChexiaoweixiuService;
import com.entity.vo.ChexiaoweixiuVO;
import com.entity.view.ChexiaoweixiuView;

@Service("chexiaoweixiuService")
public class ChexiaoweixiuServiceImpl extends ServiceImpl<ChexiaoweixiuDao, ChexiaoweixiuEntity> implements ChexiaoweixiuService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ChexiaoweixiuEntity> page = this.selectPage(
                new Query<ChexiaoweixiuEntity>(params).getPage(),
                new EntityWrapper<ChexiaoweixiuEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ChexiaoweixiuEntity> wrapper) {
		  Page<ChexiaoweixiuView> page =new Query<ChexiaoweixiuView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<ChexiaoweixiuVO> selectListVO(Wrapper<ChexiaoweixiuEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ChexiaoweixiuVO selectVO(Wrapper<ChexiaoweixiuEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ChexiaoweixiuView> selectListView(Wrapper<ChexiaoweixiuEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ChexiaoweixiuView selectView(Wrapper<ChexiaoweixiuEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
