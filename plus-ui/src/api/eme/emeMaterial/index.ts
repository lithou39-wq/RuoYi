import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { EmeMaterialVO, EmeMaterialForm, EmeMaterialQuery } from '@/api/eme/emeMaterial/types';

/**
 * 查询应急物资信息列表
 * @param query
 * @returns {*}
 */

export const listEmeMaterial = (query?: EmeMaterialQuery): AxiosPromise<EmeMaterialVO[]> => {
  return request({
    url: '/eme/emeMaterial/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询应急物资信息详细
 * @param id
 */
export const getEmeMaterial = (id: string | number): AxiosPromise<EmeMaterialVO> => {
  return request({
    url: '/eme/emeMaterial/' + id,
    method: 'get'
  });
};

/**
 * 新增应急物资信息
 * @param data
 */
export const addEmeMaterial = (data: EmeMaterialForm) => {
  return request({
    url: '/eme/emeMaterial',
    method: 'post',
    data: data
  });
};

/**
 * 修改应急物资信息
 * @param data
 */
export const updateEmeMaterial = (data: EmeMaterialForm) => {
  return request({
    url: '/eme/emeMaterial',
    method: 'put',
    data: data
  });
};

/**
 * 删除应急物资信息
 * @param id
 */
export const delEmeMaterial = (id: string | number | Array<string | number>) => {
  return request({
    url: '/eme/emeMaterial/' + id,
    method: 'delete'
  });
};
