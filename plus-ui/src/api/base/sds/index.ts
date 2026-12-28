import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { SdsVO, SdsForm, SdsQuery } from '@/api/base/sds/types';

/**
 * 查询重点监管化学品信息列表
 * @param query
 * @returns {*}
 */

export const listSds = (query?: SdsQuery): AxiosPromise<SdsVO[]> => {
  return request({
    url: '/base/sds/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询重点监管化学品信息列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllSds = (query?: SdsQuery): AxiosPromise<SdsVO[]> => {
  return request({
    url: '/base/sds/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询重点监管化学品信息详细
 * @param id
 */
export const getSds = (id: string | number): AxiosPromise<SdsVO> => {
  return request({
    url: '/base/sds/' + id,
    method: 'get'
  });
};

/**
 * 新增重点监管化学品信息
 * @param data
 */
export const addSds = (data: SdsForm) => {
  return request({
    url: '/base/sds',
    method: 'post',
    data: data
  });
};

/**
 * 修改重点监管化学品信息
 * @param data
 */
export const updateSds = (data: SdsForm) => {
  return request({
    url: '/base/sds',
    method: 'put',
    data: data
  });
};

/**
 * 删除重点监管化学品信息
 * @param id
 */
export const delSds = (id: string | number | Array<string | number>) => {
  return request({
    url: '/base/sds/' + id,
    method: 'delete'
  });
};
