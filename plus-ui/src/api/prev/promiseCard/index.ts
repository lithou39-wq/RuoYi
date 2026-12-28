import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { PromiseCardVO, PromiseCardForm, PromiseCardQuery } from '@/api/prev/promiseCard/types';

/**
 * 查询三卡信息-承诺卡列表
 * @param query
 * @returns {*}
 */

export const listPromiseCard = (query?: PromiseCardQuery): AxiosPromise<PromiseCardVO[]> => {
  return request({
    url: '/prev/promiseCard/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询三卡信息-承诺卡详细
 * @param id
 */
export const getPromiseCard = (id: string | number): AxiosPromise<PromiseCardVO> => {
  return request({
    url: '/prev/promiseCard/' + id,
    method: 'get'
  });
};

/**
 * 新增三卡信息-承诺卡
 * @param data
 */
export const addPromiseCard = (data: PromiseCardForm) => {
  return request({
    url: '/prev/promiseCard',
    method: 'post',
    data: data
  });
};

/**
 * 修改三卡信息-承诺卡
 * @param data
 */
export const updatePromiseCard = (data: PromiseCardForm) => {
  return request({
    url: '/prev/promiseCard',
    method: 'put',
    data: data
  });
};

/**
 * 删除三卡信息-承诺卡
 * @param id
 */
export const delPromiseCard = (id: string | number | Array<string | number>) => {
  return request({
    url: '/prev/promiseCard/' + id,
    method: 'delete'
  });
};
