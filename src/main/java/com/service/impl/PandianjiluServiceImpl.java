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


import com.dao.PandianjiluDao;
import com.entity.PandianjiluEntity;
import com.service.PandianjiluService;
import com.entity.vo.PandianjiluVO;
import com.entity.view.PandianjiluView;

@Service("pandianjiluService")
public class PandianjiluServiceImpl extends ServiceImpl<PandianjiluDao, PandianjiluEntity> implements PandianjiluService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<PandianjiluEntity> page = this.selectPage(
                new Query<PandianjiluEntity>(params).getPage(),
                new EntityWrapper<PandianjiluEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<PandianjiluEntity> wrapper) {
		  Page<PandianjiluView> page =new Query<PandianjiluView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<PandianjiluVO> selectListVO(Wrapper<PandianjiluEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public PandianjiluVO selectVO(Wrapper<PandianjiluEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<PandianjiluView> selectListView(Wrapper<PandianjiluEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public PandianjiluView selectView(Wrapper<PandianjiluEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
