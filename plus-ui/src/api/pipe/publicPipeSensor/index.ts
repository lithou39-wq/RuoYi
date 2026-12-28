import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { PublicPipeSensorVO, PublicPipeSensorForm, PublicPipeSensorQuery } from '@/api/pipe/publicPipeSensor/types';

/**
 * 查询公共管廊检测指标列表
 * @param query
 * @returns {*}
 */

export const listPublicPipeSensor = (query?: PublicPipeSensorQuery): AxiosPromise<PublicPipeSensorVO[]> => {
  return request({
    url: '/base/publicPipeSensor/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询公共管廊检测指标详细
 * @param id
 */
export const getPublicPipeSensor = (id: string | number): AxiosPromise<PublicPipeSensorVO> => {
  return request({
    url: '/base/publicPipeSensor/' + id,
    method: 'get'
  });
};

/**
 * 新增公共管廊检测指标
 * @param data
 */
export const addPublicPipeSensor = (data: PublicPipeSensorForm) => {
  return request({
    url: '/base/publicPipeSensor',
    method: 'post',
    data: data
  });
};

/**
 * 修改公共管廊检测指标
 * @param data
 */
export const updatePublicPipeSensor = (data: PublicPipeSensorForm) => {
  return request({
    url: '/base/publicPipeSensor',
    method: 'put',
    data: data
  });
};

/**
 * 删除公共管廊检测指标
 * @param id
 */
export const delPublicPipeSensor = (id: string | number | Array<string | number>) => {
  return request({
    url: '/base/publicPipeSensor/' + id,
    method: 'delete'
  });
};
