import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { EmeShelterVO, EmeShelterForm, EmeShelterQuery } from '@/api/eme/emeShelter/types';

/**
 * 查询应急避难场所列表
 * @param query
 * @returns {*}
 */

export const listEmeShelter = (query?: EmeShelterQuery): AxiosPromise<EmeShelterVO[]> => {
  return request({
    url: '/eme/emeShelter/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询应急避难场所详细
 * @param id
 */
export const getEmeShelter = (id: string | number): AxiosPromise<EmeShelterVO> => {
  return request({
    url: '/eme/emeShelter/' + id,
    method: 'get'
  });
};

/**
 * 新增应急避难场所
 * @param data
 */
export const addEmeShelter = (data: EmeShelterForm) => {
  return request({
    url: '/eme/emeShelter',
    method: 'post',
    data: data
  });
};

/**
 * 修改应急避难场所
 * @param data
 */
export const updateEmeShelter = (data: EmeShelterForm) => {
  return request({
    url: '/eme/emeShelter',
    method: 'put',
    data: data
  });
};

/**
 * 删除应急避难场所
 * @param id
 */
export const delEmeShelter = (id: string | number | Array<string | number>) => {
  return request({
    url: '/eme/emeShelter/' + id,
    method: 'delete'
  });
};
