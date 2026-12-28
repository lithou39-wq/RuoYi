import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { TankVO, TankForm, TankQuery } from '@/api/base/tank/types';

/**
 * 查询储罐列表
 * @param query
 * @returns {*}
 */

export const listTank = (query?: TankQuery): AxiosPromise<TankVO[]> => {
  return request({
    url: '/base/tank/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询储罐列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllTank = (query?: TankQuery): AxiosPromise<TankVO[]> => {
  return request({
    url: '/base/tank/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询储罐详细
 * @param id
 */
export const getTank = (id: string | number): AxiosPromise<TankVO> => {
  return request({
    url: '/base/tank/' + id,
    method: 'get'
  });
};

/**
 * 新增储罐
 * @param data
 */
export const addTank = (data: TankForm) => {
  return request({
    url: '/base/tank',
    method: 'post',
    data: data
  });
};

/**
 * 修改储罐
 * @param data
 */
export const updateTank = (data: TankForm) => {
  return request({
    url: '/base/tank',
    method: 'put',
    data: data
  });
};

/**
 * 删除储罐
 * @param id
 */
export const delTank = (id: string | number | Array<string | number>) => {
  return request({
    url: '/base/tank/' + id,
    method: 'delete'
  });
};
