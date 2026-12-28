import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { ProcessVO, ProcessForm, ProcessQuery } from '@/api/base/process/types';

/**
 * 查询重点监管工艺信息列表
 * @param query
 * @returns {*}
 */

export const listProcess = (query?: ProcessQuery): AxiosPromise<ProcessVO[]> => {
  return request({
    url: '/base/process/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询重点监管工艺信息列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllProcess = (query?: ProcessQuery): AxiosPromise<ProcessVO[]> => {
  return request({
    url: '/base/process/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询重点监管工艺信息详细
 * @param id
 */
export const getProcess = (id: string | number): AxiosPromise<ProcessVO> => {
  return request({
    url: '/base/process/' + id,
    method: 'get'
  });
};

/**
 * 新增重点监管工艺信息
 * @param data
 */
export const addProcess = (data: ProcessForm) => {
  return request({
    url: '/base/process',
    method: 'post',
    data: data
  });
};

/**
 * 修改重点监管工艺信息
 * @param data
 */
export const updateProcess = (data: ProcessForm) => {
  return request({
    url: '/base/process',
    method: 'put',
    data: data
  });
};

/**
 * 删除重点监管工艺信息
 * @param id
 */
export const delProcess = (id: string | number | Array<string | number>) => {
  return request({
    url: '/base/process/' + id,
    method: 'delete'
  });
};
