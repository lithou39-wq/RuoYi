import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { EmeProcessVO, EmeProcessForm, EmeProcessQuery } from '@/api/eme/emeProcess/types';

/**
 * 查询应急工艺库列表
 * @param query
 * @returns {*}
 */

export const listEmeProcess = (query?: EmeProcessQuery): AxiosPromise<EmeProcessVO[]> => {
  return request({
    url: '/eme/emeProcess/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询应急工艺库详细
 * @param id
 */
export const getEmeProcess = (id: string | number): AxiosPromise<EmeProcessVO> => {
  return request({
    url: '/eme/emeProcess/' + id,
    method: 'get'
  });
};

/**
 * 新增应急工艺库
 * @param data
 */
export const addEmeProcess = (data: EmeProcessForm) => {
  return request({
    url: '/eme/emeProcess',
    method: 'post',
    data: data
  });
};

/**
 * 修改应急工艺库
 * @param data
 */
export const updateEmeProcess = (data: EmeProcessForm) => {
  return request({
    url: '/eme/emeProcess',
    method: 'put',
    data: data
  });
};

/**
 * 删除应急工艺库
 * @param id
 */
export const delEmeProcess = (id: string | number | Array<string | number>) => {
  return request({
    url: '/eme/emeProcess/' + id,
    method: 'delete'
  });
};
