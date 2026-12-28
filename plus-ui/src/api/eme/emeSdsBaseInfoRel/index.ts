import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { EmeSdsBaseInfoRelVO, EmeSdsBaseInfoRelForm, EmeSdsBaseInfoRelQuery } from '@/api/eme/emeSdsBaseInfoRel/types';

/**
 * 查询危化品基础信息列表
 * @param query
 * @returns {*}
 */

export const listEmeSdsBaseInfoRel = (query?: EmeSdsBaseInfoRelQuery): AxiosPromise<EmeSdsBaseInfoRelVO[]> => {
  return request({
    url: '/eme/emeSdsBaseInfoRel/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询危化品基础信息列表(全部)
 * @param query
 * @returns {*}
 */

export const listAllEmeSdsBaseInfoRel = (query?: EmeSdsBaseInfoRelQuery): AxiosPromise<EmeSdsBaseInfoRelVO[]> => {
  return request({
    url: '/eme/emeSdsBaseInfoRel/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询危化品基础信息详细
 * @param id
 */
export const getEmeSdsBaseInfoRel = (id: string | number): AxiosPromise<EmeSdsBaseInfoRelVO> => {
  return request({
    url: '/eme/emeSdsBaseInfoRel/' + id,
    method: 'get'
  });
};

/**
 * 新增危化品基础信息
 * @param data
 */
export const addEmeSdsBaseInfoRel = (data: EmeSdsBaseInfoRelForm) => {
  return request({
    url: '/eme/emeSdsBaseInfoRel',
    method: 'post',
    data: data
  });
};

/**
 * 修改危化品基础信息
 * @param data
 */
export const updateEmeSdsBaseInfoRel = (data: EmeSdsBaseInfoRelForm) => {
  return request({
    url: '/eme/emeSdsBaseInfoRel',
    method: 'put',
    data: data
  });
};

/**
 * 删除危化品基础信息
 * @param id
 */
export const delEmeSdsBaseInfoRel = (id: string | number | Array<string | number>) => {
  return request({
    url: '/eme/emeSdsBaseInfoRel/' + id,
    method: 'delete'
  });
};
