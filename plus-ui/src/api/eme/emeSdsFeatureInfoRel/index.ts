import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { EmeSdsFeatureInfoRelVO, EmeSdsFeatureInfoRelForm, EmeSdsFeatureInfoRelQuery } from '@/api/eme/emeSdsFeatureInfoRel/types';

/**
 * 查询危化品特性信息列表
 * @param query
 * @returns {*}
 */

export const listEmeSdsFeatureInfoRel = (query?: EmeSdsFeatureInfoRelQuery): AxiosPromise<EmeSdsFeatureInfoRelVO[]> => {
  return request({
    url: '/eme/emeSdsFeatureInfoRel/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询危化品特性信息列表(全部)
 * @param query
 * @returns {*}
 */

export const listAllEmeSdsFeatureInfoRel = (query?: EmeSdsFeatureInfoRelQuery): AxiosPromise<EmeSdsFeatureInfoRelVO[]> => {
  return request({
    url: '/eme/emeSdsFeatureInfoRel/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询危化品特性信息详细
 * @param id
 */
export const getEmeSdsFeatureInfoRel = (id: string | number): AxiosPromise<EmeSdsFeatureInfoRelVO> => {
  return request({
    url: '/eme/emeSdsFeatureInfoRel/' + id,
    method: 'get'
  });
};

/**
 * 新增危化品特性信息
 * @param data
 */
export const addEmeSdsFeatureInfoRel = (data: EmeSdsFeatureInfoRelForm) => {
  return request({
    url: '/eme/emeSdsFeatureInfoRel',
    method: 'post',
    data: data
  });
};

/**
 * 修改危化品特性信息
 * @param data
 */
export const updateEmeSdsFeatureInfoRel = (data: EmeSdsFeatureInfoRelForm) => {
  return request({
    url: '/eme/emeSdsFeatureInfoRel',
    method: 'put',
    data: data
  });
};

/**
 * 删除危化品特性信息
 * @param id
 */
export const delEmeSdsFeatureInfoRel = (id: string | number | Array<string | number>) => {
  return request({
    url: '/eme/emeSdsFeatureInfoRel/' + id,
    method: 'delete'
  });
};
