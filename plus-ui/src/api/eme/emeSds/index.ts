import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { EmeSdsVO, EmeSdsForm, EmeSdsQuery } from '@/api/eme/emeSds/types';

/**
 * 查询应急危化品库列表
 * @param query
 * @returns {*}
 */

export const listEmeSds = (query?: EmeSdsQuery): AxiosPromise<EmeSdsVO[]> => {
  return request({
    url: '/eme/emeSds/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询应急危化品库详细
 * @param id
 */
export const getEmeSds = (id: string | number): AxiosPromise<EmeSdsVO> => {
  return request({
    url: '/eme/emeSds/' + id,
    method: 'get'
  });
};

/**
 * 新增应急危化品库
 * @param data
 */
export const addEmeSds = (data: EmeSdsForm) => {
  return request({
    url: '/eme/emeSds',
    method: 'post',
    data: data
  });
};

/**
 * 修改应急危化品库
 * @param data
 */
export const updateEmeSds = (data: EmeSdsForm) => {
  return request({
    url: '/eme/emeSds',
    method: 'put',
    data: data
  });
};

/**
 * 删除应急危化品库
 * @param id
 */
export const delEmeSds = (id: string | number | Array<string | number>) => {
  return request({
    url: '/eme/emeSds/' + id,
    method: 'delete'
  });
};

/**
 * 查询所有应急危化品库
 */
export const listAllEmeSds = (): AxiosPromise<EmeSdsVO[]> => {
  return request({
    url: '/eme/emeSds/listAll',
    method: 'get'
  });
};
