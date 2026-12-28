import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { EmeSdsOtherInfoRelVO, EmeSdsOtherInfoRelForm, EmeSdsOtherInfoRelQuery } from '@/api/eme/emeSdsOtherInfoRel/types';

/**
 * 查询危化品其他信息列表
 * @param query
 * @returns {*}
 */

export const listEmeSdsOtherInfoRel = (query?: EmeSdsOtherInfoRelQuery): AxiosPromise<EmeSdsOtherInfoRelVO[]> => {
  return request({
    url: '/eme/emeSdsOtherInfoRel/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询危化品其他信息列表(全部)
 * @param query
 * @returns {*}
 */

export const listAllEmeSdsOtherInfoRel = (query?: EmeSdsOtherInfoRelQuery): AxiosPromise<EmeSdsOtherInfoRelVO[]> => {
  return request({
    url: '/eme/emeSdsOtherInfoRel/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询危化品其他信息详细
 * @param id
 */
export const getEmeSdsOtherInfoRel = (id: string | number): AxiosPromise<EmeSdsOtherInfoRelVO> => {
  return request({
    url: '/eme/emeSdsOtherInfoRel/' + id,
    method: 'get'
  });
};

/**
 * 新增危化品其他信息
 * @param data
 */
export const addEmeSdsOtherInfoRel = (data: EmeSdsOtherInfoRelForm) => {
  return request({
    url: '/eme/emeSdsOtherInfoRel',
    method: 'post',
    data: data
  });
};

/**
 * 修改危化品其他信息
 * @param data
 */
export const updateEmeSdsOtherInfoRel = (data: EmeSdsOtherInfoRelForm) => {
  return request({
    url: '/eme/emeSdsOtherInfoRel',
    method: 'put',
    data: data
  });
};

/**
 * 删除危化品其他信息
 * @param id
 */
export const delEmeSdsOtherInfoRel = (id: string | number | Array<string | number>) => {
  return request({
    url: '/eme/emeSdsOtherInfoRel/' + id,
    method: 'delete'
  });
};
