import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { PublicPipeInspectionVO, PublicPipeInspectionForm, PublicPipeInspectionQuery } from '@/api/pipe/publicPipeInspection/types';

/**
 * 查询公共管廊巡检记录列表
 * @param query
 * @returns {*}
 */

export const listPublicPipeInspection = (query?: PublicPipeInspectionQuery): AxiosPromise<PublicPipeInspectionVO[]> => {
  return request({
    url: '/base/publicPipeInspection/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询公共管廊巡检记录详细
 * @param id
 */
export const getPublicPipeInspection = (id: string | number): AxiosPromise<PublicPipeInspectionVO> => {
  return request({
    url: '/base/publicPipeInspection/' + id,
    method: 'get'
  });
};

/**
 * 新增公共管廊巡检记录
 * @param data
 */
export const addPublicPipeInspection = (data: PublicPipeInspectionForm) => {
  return request({
    url: '/base/publicPipeInspection',
    method: 'post',
    data: data
  });
};

/**
 * 修改公共管廊巡检记录
 * @param data
 */
export const updatePublicPipeInspection = (data: PublicPipeInspectionForm) => {
  return request({
    url: '/base/publicPipeInspection',
    method: 'put',
    data: data
  });
};

/**
 * 删除公共管廊巡检记录
 * @param id
 */
export const delPublicPipeInspection = (id: string | number | Array<string | number>) => {
  return request({
    url: '/base/publicPipeInspection/' + id,
    method: 'delete'
  });
};
