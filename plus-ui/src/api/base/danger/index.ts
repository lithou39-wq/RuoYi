import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { DangerVO, DangerForm, DangerQuery } from '@/api/base/danger/types';

/**
 * 查询重大危险源信息列表
 * @param query
 * @returns {*}
 */

export const listDanger = (query?: DangerQuery): AxiosPromise<DangerVO[]> => {
  return request({
    url: '/base/danger/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询重大危险源信息列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllDanger = (query?: DangerQuery): AxiosPromise<DangerVO[]> => {
  return request({
    url: '/base/danger/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询重大危险源信息详细
 * @param id
 */
export const getDanger = (id: string | number): AxiosPromise<DangerVO> => {
  return request({
    url: '/base/danger/' + id,
    method: 'get'
  });
};

/**
 * 新增重大危险源信息
 * @param data
 */
export const addDanger = (data: DangerForm) => {
  return request({
    url: '/base/danger',
    method: 'post',
    data: data
  });
};

/**
 * 修改重大危险源信息
 * @param data
 */
export const updateDanger = (data: DangerForm) => {
  return request({
    url: '/base/danger',
    method: 'put',
    data: data
  });
};

/**
 * 删除重大危险源信息
 * @param id
 */
export const delDanger = (id: string | number | Array<string | number>) => {
  return request({
    url: '/base/danger/' + id,
    method: 'delete'
  });
};
