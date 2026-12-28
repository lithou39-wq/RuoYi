import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { TankAreaVO, TankAreaForm, TankAreaQuery } from '@/api/base/tankArea/types';

/**
 * 查询罐区列表
 * @param query
 * @returns {*}
 */

export const listTankArea = (query?: TankAreaQuery): AxiosPromise<TankAreaVO[]> => {
  return request({
    url: '/base/tankArea/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询罐区列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllTankArea = (query?: TankAreaQuery): AxiosPromise<TankAreaVO[]> => {
  return request({
    url: '/base/tankArea/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询罐区详细
 * @param id
 */
export const getTankArea = (id: string | number): AxiosPromise<TankAreaVO> => {
  return request({
    url: '/base/tankArea/' + id,
    method: 'get'
  });
};

/**
 * 新增罐区
 * @param data
 */
export const addTankArea = (data: TankAreaForm) => {
  return request({
    url: '/base/tankArea',
    method: 'post',
    data: data
  });
};

/**
 * 修改罐区
 * @param data
 */
export const updateTankArea = (data: TankAreaForm) => {
  return request({
    url: '/base/tankArea',
    method: 'put',
    data: data
  });
};

/**
 * 删除罐区
 * @param id
 */
export const delTankArea = (id: string | number | Array<string | number>) => {
  return request({
    url: '/base/tankArea/' + id,
    method: 'delete'
  });
};
