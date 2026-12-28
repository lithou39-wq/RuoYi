import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { KnowCardVO, KnowCardForm, KnowCardQuery } from '@/api/prev/knowCard/types';

/**
 * 查询三卡信息-应知卡列表
 * @param query
 * @returns {*}
 */

export const listKnowCard = (query?: KnowCardQuery): AxiosPromise<KnowCardVO[]> => {
  return request({
    url: '/prev/knowCard/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询三卡信息-应知卡详细
 * @param id
 */
export const getKnowCard = (id: string | number): AxiosPromise<KnowCardVO> => {
  return request({
    url: '/prev/knowCard/' + id,
    method: 'get'
  });
};

/**
 * 新增三卡信息-应知卡
 * @param data
 */
export const addKnowCard = (data: KnowCardForm) => {
  return request({
    url: '/prev/knowCard',
    method: 'post',
    data: data
  });
};

/**
 * 修改三卡信息-应知卡
 * @param data
 */
export const updateKnowCard = (data: KnowCardForm) => {
  return request({
    url: '/prev/knowCard',
    method: 'put',
    data: data
  });
};

/**
 * 删除三卡信息-应知卡
 * @param id
 */
export const delKnowCard = (id: string | number | Array<string | number>) => {
  return request({
    url: '/prev/knowCard/' + id,
    method: 'delete'
  });
};
