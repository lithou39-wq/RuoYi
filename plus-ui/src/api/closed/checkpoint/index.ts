import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { CheckpointVO, CheckpointForm, CheckpointQuery } from '@/api/closed/checkpoint/types';

/**
 * 查询卡口管理列表
 * @param query
 * @returns {*}
 */

export const listCheckpoint = (query?: CheckpointQuery): AxiosPromise<CheckpointVO[]> => {
  return request({
    url: '/closed/checkpoint/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询卡口管理详细
 * @param id
 */
export const getCheckpoint = (id: string | number): AxiosPromise<CheckpointVO> => {
  return request({
    url: '/closed/checkpoint/' + id,
    method: 'get'
  });
};

/**
 * 新增卡口管理
 * @param data
 */
export const addCheckpoint = (data: CheckpointForm) => {
  return request({
    url: '/closed/checkpoint',
    method: 'post',
    data: data
  });
};

/**
 * 修改卡口管理
 * @param data
 */
export const updateCheckpoint = (data: CheckpointForm) => {
  return request({
    url: '/closed/checkpoint',
    method: 'put',
    data: data
  });
};

/**
 * 删除卡口管理
 * @param id
 */
export const delCheckpoint = (id: string | number | Array<string | number>) => {
  return request({
    url: '/closed/checkpoint/' + id,
    method: 'delete'
  });
};
