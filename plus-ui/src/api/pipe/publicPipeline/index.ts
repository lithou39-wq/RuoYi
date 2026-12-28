import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { PublicPipelineVO, PublicPipelineForm, PublicPipelineQuery } from '@/api/pipe/publicPipeline/types';

/**
 * 查询公共管线基础信息列表
 * @param query
 * @returns {*}
 */

export const listPublicPipeline = (query?: PublicPipelineQuery): AxiosPromise<PublicPipelineVO[]> => {
  return request({
    url: '/base/publicPipeline/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询公共管线基础信息详细
 * @param id
 */
export const getPublicPipeline = (id: string | number): AxiosPromise<PublicPipelineVO> => {
  return request({
    url: '/base/publicPipeline/' + id,
    method: 'get'
  });
};

/**
 * 新增公共管线基础信息
 * @param data
 */
export const addPublicPipeline = (data: PublicPipelineForm) => {
  return request({
    url: '/base/publicPipeline',
    method: 'post',
    data: data
  });
};

/**
 * 修改公共管线基础信息
 * @param data
 */
export const updatePublicPipeline = (data: PublicPipelineForm) => {
  return request({
    url: '/base/publicPipeline',
    method: 'put',
    data: data
  });
};

/**
 * 删除公共管线基础信息
 * @param id
 */
export const delPublicPipeline = (id: string | number | Array<string | number>) => {
  return request({
    url: '/base/publicPipeline/' + id,
    method: 'delete'
  });
};
/**
 * 查询所有公共管道列表
 */
export const listAllPublicPipeline = (): AxiosPromise<PublicPipelineVO[]> => {
  return request({
    url: '/base/publicPipeline/listAll',
    method: 'get'
  });
};
