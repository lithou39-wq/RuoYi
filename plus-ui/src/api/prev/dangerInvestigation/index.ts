import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { DangerInvestigationVO, DangerInvestigationForm, DangerInvestigationQuery } from '@/api/prev/dangerInvestigation/types';

/**
 * 查询隐患信息数据列表
 * @param query
 * @returns {*}
 */

export const listDangerInvestigation = (query?: DangerInvestigationQuery): AxiosPromise<DangerInvestigationVO[]> => {
  return request({
    url: '/prev/dangerInvestigation/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询隐患信息数据列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllDangerInvestigation = (query?: DangerInvestigationQuery): AxiosPromise<DangerInvestigationVO[]> => {
  return request({
    url: '/prev/dangerInvestigation/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询隐患信息数据详细
 * @param id
 */
export const getDangerInvestigation = (id: string | number): AxiosPromise<DangerInvestigationVO> => {
  return request({
    url: '/prev/dangerInvestigation/' + id,
    method: 'get'
  });
};

/**
 * 新增隐患信息数据
 * @param data
 */
export const addDangerInvestigation = (data: DangerInvestigationForm) => {
  return request({
    url: '/prev/dangerInvestigation',
    method: 'post',
    data: data
  });
};

/**
 * 修改隐患信息数据
 * @param data
 */
export const updateDangerInvestigation = (data: DangerInvestigationForm) => {
  return request({
    url: '/prev/dangerInvestigation',
    method: 'put',
    data: data
  });
};

/**
 * 删除隐患信息数据
 * @param id
 */
export const delDangerInvestigation = (id: string | number | Array<string | number>) => {
  return request({
    url: '/prev/dangerInvestigation/' + id,
    method: 'delete'
  });
};
