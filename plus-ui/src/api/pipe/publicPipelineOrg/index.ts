import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { PublicPipelineOrgVO, PublicPipelineOrgForm, PublicPipelineOrgQuery } from '@/api/pipe/publicPipelineOrg/types';

/**
 * 查询公共管线使用单位管理列表
 * @param query
 * @returns {*}
 */

export const listPublicPipelineOrg = (query?: PublicPipelineOrgQuery): AxiosPromise<PublicPipelineOrgVO[]> => {
  return request({
    url: '/base/publicPipelineOrg/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询公共管线使用单位管理详细
 * @param id
 */
export const getPublicPipelineOrg = (id: string | number): AxiosPromise<PublicPipelineOrgVO> => {
  return request({
    url: '/base/publicPipelineOrg/' + id,
    method: 'get'
  });
};

/**
 * 新增公共管线使用单位管理
 * @param data
 */
export const addPublicPipelineOrg = (data: PublicPipelineOrgForm) => {
  return request({
    url: '/base/publicPipelineOrg',
    method: 'post',
    data: data
  });
};

/**
 * 修改公共管线使用单位管理
 * @param data
 */
export const updatePublicPipelineOrg = (data: PublicPipelineOrgForm) => {
  return request({
    url: '/base/publicPipelineOrg',
    method: 'put',
    data: data
  });
};

/**
 * 删除公共管线使用单位管理
 * @param id
 */
export const delPublicPipelineOrg = (id: string | number | Array<string | number>) => {
  return request({
    url: '/base/publicPipelineOrg/' + id,
    method: 'delete'
  });
};
