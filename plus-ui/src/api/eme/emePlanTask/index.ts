import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { EmePlanTaskVO, EmePlanTaskForm, EmePlanTaskQuery } from '@/api/eme/emePlanTask/types';

/**
 * 查询预案节点任务列表
 * @param query
 * @returns {*}
 */

export const listEmePlanTask = (query?: EmePlanTaskQuery): AxiosPromise<EmePlanTaskVO[]> => {
  return request({
    url: '/eme/emePlanTask/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询预案节点任务列表(全部)
 * @param query
 * @returns {*}
 */

export const listAllEmePlanTask = (query?: Partial<EmePlanTaskQuery>): AxiosPromise<EmePlanTaskVO[]> => {
  return request({
    url: '/eme/emePlanTask/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询预案节点任务详细
 * @param id
 */
export const getEmePlanTask = (id: string | number): AxiosPromise<EmePlanTaskVO> => {
  return request({
    url: '/eme/emePlanTask/' + id,
    method: 'get'
  });
};

/**
 * 新增预案节点任务
 * @param data
 */
export const addEmePlanTask = (data: EmePlanTaskForm) => {
  return request({
    url: '/eme/emePlanTask',
    method: 'post',
    data: data
  });
};

/**
 * 修改预案节点任务
 * @param data
 */
export const updateEmePlanTask = (data: EmePlanTaskForm) => {
  return request({
    url: '/eme/emePlanTask',
    method: 'put',
    data: data
  });
};

/**
 * 删除预案节点任务
 * @param id
 */
export const delEmePlanTask = (id: string | number | Array<string | number>) => {
  return request({
    url: '/eme/emePlanTask/' + id,
    method: 'delete'
  });
};
