import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { OperationEffectVO, OperationEffectForm, OperationEffectQuery } from '@/api/prev/operationEffect/types';

/**
 * 查询双重预防机制运行效果得分列表
 * @param query
 * @returns {*}
 */

export const listOperationEffect = (query?: OperationEffectQuery): AxiosPromise<OperationEffectVO[]> => {
  return request({
    url: '/prev/operationEffect/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询双重预防机制运行效果得分详细
 * @param id
 */
export const getOperationEffect = (id: string | number): AxiosPromise<OperationEffectVO> => {
  return request({
    url: '/prev/operationEffect/' + id,
    method: 'get'
  });
};

/**
 * 查询双重预防机制运行效果得分详细
 * @param query
 * @returns {*} 
 */
export const getRealTimeDashboard = (query?: OperationEffectQuery): AxiosPromise<OperationEffectVO> => {
  return request({
    url: '/prev/operationEffect/realTimeDashboard',
    method: 'get',
    params: query
  });
};

/**
 * 新增双重预防机制运行效果得分
 * @param data
 */
export const addOperationEffect = (data: OperationEffectForm) => {
  return request({
    url: '/prev/operationEffect',
    method: 'post',
    data: data
  });
};

/**
 * 修改双重预防机制运行效果得分
 * @param data
 */
export const updateOperationEffect = (data: OperationEffectForm) => {
  return request({
    url: '/prev/operationEffect',
    method: 'put',
    data: data
  });
};

/**
 * 删除双重预防机制运行效果得分
 * @param id
 */
export const delOperationEffect = (id: string | number | Array<string | number>) => {
  return request({
    url: '/prev/operationEffect/' + id,
    method: 'delete'
  });
};
