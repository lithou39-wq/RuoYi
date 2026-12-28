import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { EmeAccidentVO, EmeAccidentForm, EmeAccidentQuery } from '@/api/eme/emeAccident/types';

/**
 * 查询事故事件信息列表
 * @param query
 * @returns {*}
 */

export const listEmeAccident = (query?: EmeAccidentQuery): AxiosPromise<EmeAccidentVO[]> => {
  return request({
    url: '/eme/emeAccident/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询事故事件信息详细
 * @param id
 */
export const getEmeAccident = (id: string | number): AxiosPromise<EmeAccidentVO> => {
  return request({
    url: '/eme/emeAccident/' + id,
    method: 'get'
  });
};

/**
 * 新增事故事件信息
 * @param data
 */
export const addEmeAccident = (data: EmeAccidentForm) => {
  return request({
    url: '/eme/emeAccident',
    method: 'post',
    data: data
  });
};

/**
 * 修改事故事件信息
 * @param data
 */
export const updateEmeAccident = (data: EmeAccidentForm) => {
  return request({
    url: '/eme/emeAccident',
    method: 'put',
    data: data
  });
};

/**
 * 更新事故事件事故状态
 * @param data
 */
export const updateStatus = (data: any) => {
  return request({
    url: '/eme/emeAccident/updateStatus',
    method: 'put',
    params: data
  });
};

/**
 * 删除事故事件信息
 * @param id
 */
export const delEmeAccident = (id: string | number | Array<string | number>) => {
  return request({
    url: '/eme/emeAccident/' + id,
    method: 'delete'
  });
};
