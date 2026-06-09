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


import com.dao.BaofeijiluDao;
import com.entity.BaofeijiluEntity;
import com.service.BaofeijiluService;
import com.entity.vo.BaofeijiluVO;
import com.entity.view.BaofeijiluView;

@Service("baofeijiluService")
public class BaofeijiluServiceImpl extends ServiceImpl<BaofeijiluDao, BaofeijiluEntity> implements BaofeijiluService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<BaofeijiluEntity> page = this.selectPage(
                new Query<BaofeijiluEntity>(params).getPage(),
                new EntityWrapper<BaofeijiluEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<BaofeijiluEntity> wrapper) {
		  Page<BaofeijiluView> page =new Query<BaofeijiluView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<BaofeijiluVO> selectListVO(Wrapper<BaofeijiluEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public BaofeijiluVO selectVO(Wrapper<BaofeijiluEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<BaofeijiluView> selectListView(Wrapper<BaofeijiluEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public BaofeijiluView selectView(Wrapper<BaofeijiluEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
