import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { TitkGroundVO, TitkGroundForm, TitkGroundQuery } from '@/api/tikt/titkGround/types';

/**
 * 查询动土安全作业票列表
 * @param query
 * @returns {*}
 */

export const listTitkGround = (query?: TitkGroundQuery): AxiosPromise<TitkGroundVO[]> => {
  return request({
    url: '/tikt/titkGround/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询动土安全作业票列表（全部）
 */
export const listAllTitkGround = (query?: TitkGroundQuery): AxiosPromise<TitkGroundVO[]> => {
  return request({
    url: '/tikt/titkGround/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询动土安全作业票详细
 * @param id
 */
export const getTitkGround = (id: string | number): AxiosPromise<TitkGroundVO> => {
  return request({
    url: '/tikt/titkGround/' + id,
    method: 'get'
  });
};

/**
 * 新增动土安全作业票
 * @param data
 */
export const addTitkGround = (data: TitkGroundForm) => {
  return request({
    url: '/tikt/titkGround',
    method: 'post',
    data: data
  });
};

/**
 * 修改动土安全作业票
 * @param data
 */
export const updateTitkGround = (data: TitkGroundForm) => {
  return request({
    url: '/tikt/titkGround',
    method: 'put',
    data: data
  });
};

/**
 * 删除动土安全作业票
 * @param id
 */
export const delTitkGround = (id: string | number | Array<string | number>) => {
  return request({
    url: '/tikt/titkGround/' + id,
    method: 'delete'
  });
};
