import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { PublicPipeframeVO, PublicPipeframeForm, PublicPipeframeQuery } from '@/api/pipe/publicPipeframe/types';

/**
 * 查询公共管架基础信息列表
 * @param query
 * @returns {*}
 */

export const listPublicPipeframe = (query?: PublicPipeframeQuery): AxiosPromise<PublicPipeframeVO[]> => {
  return request({
    url: '/base/publicPipeframe/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询公共管架基础信息详细
 * @param id
 */
export const getPublicPipeframe = (id: string | number): AxiosPromise<PublicPipeframeVO> => {
  return request({
    url: '/base/publicPipeframe/' + id,
    method: 'get'
  });
};

/**
 * 新增公共管架基础信息
 * @param data
 */
export const addPublicPipeframe = (data: PublicPipeframeForm) => {
  return request({
    url: '/base/publicPipeframe',
    method: 'post',
    data: data
  });
};

/**
 * 修改公共管架基础信息
 * @param data
 */
export const updatePublicPipeframe = (data: PublicPipeframeForm) => {
  return request({
    url: '/base/publicPipeframe',
    method: 'put',
    data: data
  });
};

/**
 * 删除公共管架基础信息
 * @param id
 */
export const delPublicPipeframe = (id: string | number | Array<string | number>) => {
  return request({
    url: '/base/publicPipeframe/' + id,
    method: 'delete'
  });
};
