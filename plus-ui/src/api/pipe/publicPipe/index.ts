import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { PublicPipeVO, PublicPipeForm, PublicPipeQuery } from '@/api/pipe/publicPipe/types';

/**
 * 查询公共管廊基础信息列表
 * @param query
 * @returns {*}
 */

export const listPublicPipe = (query?: PublicPipeQuery): AxiosPromise<PublicPipeVO[]> => {
  return request({
    url: '/base/publicPipe/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询公共管廊基础信息详细
 * @param id
 */
export const getPublicPipe = (id: string | number): AxiosPromise<PublicPipeVO> => {
  return request({
    url: '/base/publicPipe/' + id,
    method: 'get'
  });
};

/**
 * 新增公共管廊基础信息
 * @param data
 */
export const addPublicPipe = (data: PublicPipeForm) => {
  return request({
    url: '/base/publicPipe',
    method: 'post',
    data: data
  });
};

/**
 * 修改公共管廊基础信息
 * @param data
 */
export const updatePublicPipe = (data: PublicPipeForm) => {
  return request({
    url: '/base/publicPipe',
    method: 'put',
    data: data
  });
};

/**
 * 删除公共管廊基础信息
 * @param id
 */
export const delPublicPipe = (id: string | number | Array<string | number>) => {
  return request({
    url: '/base/publicPipe/' + id,
    method: 'delete'
  });
};

/**
 * 查询所有公共管廊基础信息
 */
export const listAllPublicPipe = (): AxiosPromise<PublicPipeVO[]> => {
  return request({
    url: '/base/publicPipe/listAll',
    method: 'get'
  });
};
