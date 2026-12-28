import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { TitkLiftVO, TitkLiftForm, TitkLiftQuery } from '@/api/tikt/titkLift/types';

/**
 * 查询吊装安全作业票列表
 * @param query
 * @returns {*}
 */

export const listTitkLift = (query?: TitkLiftQuery): AxiosPromise<TitkLiftVO[]> => {
  return request({
    url: '/tikt/titkLift/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询吊装安全作业票列表（全部）
 */
export const listAllTitkLift = (query?: TitkLiftQuery): AxiosPromise<TitkLiftVO[]> => {
  return request({
    url: '/tikt/titkLift/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询吊装安全作业票详细
 * @param id
 */
export const getTitkLift = (id: string | number): AxiosPromise<TitkLiftVO> => {
  return request({
    url: '/tikt/titkLift/' + id,
    method: 'get'
  });
};

/**
 * 新增吊装安全作业票
 * @param data
 */
export const addTitkLift = (data: TitkLiftForm) => {
  return request({
    url: '/tikt/titkLift',
    method: 'post',
    data: data
  });
};

/**
 * 修改吊装安全作业票
 * @param data
 */
export const updateTitkLift = (data: TitkLiftForm) => {
  return request({
    url: '/tikt/titkLift',
    method: 'put',
    data: data
  });
};

/**
 * 删除吊装安全作业票
 * @param id
 */
export const delTitkLift = (id: string | number | Array<string | number>) => {
  return request({
    url: '/tikt/titkLift/' + id,
    method: 'delete'
  });
};