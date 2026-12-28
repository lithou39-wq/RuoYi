import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { EmeDrillProcessVO, EmeDrillProcessForm, EmeDrillProcessQuery } from '@/api/eme/emeDrillProcess/types';

/**
 * 查询应急演练实施过程记录信息列表
 * @param query
 * @returns {*}
 */

export const listEmeDrillProcess = (query?: EmeDrillProcessQuery): AxiosPromise<EmeDrillProcessVO[]> => {
  return request({
    url: '/eme/emeDrillProcess/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询应急演练实施过程记录信息详细
 * @param id
 */
export const getEmeDrillProcess = (id: string | number): AxiosPromise<EmeDrillProcessVO> => {
  return request({
    url: '/eme/emeDrillProcess/' + id,
    method: 'get'
  });
};

/**
 * 新增应急演练实施过程记录信息
 * @param data
 */
export const addEmeDrillProcess = (data: EmeDrillProcessForm) => {
  return request({
    url: '/eme/emeDrillProcess',
    method: 'post',
    data: data
  });
};

/**
 * 修改应急演练实施过程记录信息
 * @param data
 */
export const updateEmeDrillProcess = (data: EmeDrillProcessForm) => {
  return request({
    url: '/eme/emeDrillProcess',
    method: 'put',
    data: data
  });
};

/**
 * 删除应急演练实施过程记录信息
 * @param id
 */
export const delEmeDrillProcess = (id: string | number | Array<string | number>) => {
  return request({
    url: '/eme/emeDrillProcess/' + id,
    method: 'delete'
  });
};
