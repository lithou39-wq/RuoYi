import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { PositioningCardVO, PositioningCardForm, PositioningCardQuery } from '@/api/close/positioningCard/types';

/**
 * 查询定位卡管理列表
 * @param query
 * @returns {*}
 */

export const listPositioningCard = (query?: PositioningCardQuery): AxiosPromise<PositioningCardVO[]> => {
  return request({
    url: '/close/positioningCard/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询定位卡管理详细
 * @param id
 */
export const getPositioningCard = (id: string | number): AxiosPromise<PositioningCardVO> => {
  return request({
    url: '/close/positioningCard/' + id,
    method: 'get'
  });
};

/**
 * 新增定位卡管理
 * @param data
 */
export const addPositioningCard = (data: PositioningCardForm) => {
  return request({
    url: '/close/positioningCard',
    method: 'post',
    data: data
  });
};

/**
 * 修改定位卡管理
 * @param data
 */
export const updatePositioningCard = (data: PositioningCardForm) => {
  return request({
    url: '/close/positioningCard',
    method: 'put',
    data: data
  });
};

/**
 * 删除定位卡管理
 * @param id
 */
export const delPositioningCard = (id: string | number | Array<string | number>) => {
  return request({
    url: '/close/positioningCard/' + id,
    method: 'delete'
  });
};
